import 'dart:async';
import 'dart:io';

import 'package:camera/camera.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:image_picker/image_picker.dart';

import 'package:berseri/features/camera/data/audio_capture_feedback.dart';
import 'package:berseri/features/camera/domain/capture_feedback.dart';
import 'package:berseri/features/classification/classification_provider.dart';
import 'package:berseri/features/notifications/notification_service.dart';

final captureFeedbackProvider = Provider<CaptureFeedback>((ref) {
  final feedback = AudioCaptureFeedback();
  ref.onDispose(feedback.dispose);
  return feedback;
});

class CameraState {
  final CameraController controller;
  final List<CameraDescription> cameras;
  final int selectedIndex;
  final bool isFlashOn;
  final XFile? imageFile;

  const CameraState({
    required this.controller,
    required this.cameras,
    required this.selectedIndex,
    this.isFlashOn = false,
    this.imageFile,
  });

  bool get canUseFlash =>
      cameras[selectedIndex].lensDirection == CameraLensDirection.back;

  CameraState copyWith({
    CameraController? controller,
    int? selectedIndex,
    bool? isFlashOn,
    XFile? imageFile,
    bool clearImage = false,
  }) {
    return CameraState(
      controller: controller ?? this.controller,
      cameras: cameras,
      selectedIndex: selectedIndex ?? this.selectedIndex,
      isFlashOn: isFlashOn ?? this.isFlashOn,
      imageFile: clearImage ? null : (imageFile ?? this.imageFile),
    );
  }
}

class CameraNotifier extends AsyncNotifier<CameraState> {
  final ImagePicker _picker = ImagePicker();
  CameraController? _controller;

;

  Future<void> takePicture() async {
    final current = state.asData?.value;
    if (current == null || current.controller.value.isTakingPicture) return;

    // Cekrek berbunyi bersamaan dengan capture, tidak menunggu suara selesai.
    unawaited(ref.read(captureFeedbackProvider).shutter());

    final file = await current.controller.takePicture();
    state = AsyncData(current.copyWith(imageFile: file));
    await ref.read(classificationProvider.notifier).classify(File(file.path));
  }

    Future<void> pickFromGallery() async {
    final current = state.asData?.value;
    if (current == null) return;

    final picked = await _picker.pickImage(
      source: ImageSource.gallery,
      maxWidth: 1280,
      maxHeight: 1280,
      imageQuality: 85,
    );
    if (picked == null) return;

    state = AsyncData(current.copyWith(imageFile: picked));
    await ref.read(classificationProvider.notifier).classify(File(picked.path));
  }

  void retakePicture() {
    final current = state.asData?.value;
    if (current == null) return;

    state = AsyncData(current.copyWith(clearImage: true));
    ref.read(classificationProvider.notifier).reset();
  }

  Future<void> confirmPicture() async {
    final current = state.asData?.value;
    final image = current?.imageFile;
    if (current == null || image == null) return;

    NotificationService.instance.onScanCompleted();

    ref.read(classificationProvider.notifier).reset();
    state = AsyncData(current.copyWith(clearImage: true));
  }
}

final cameraProvider =
    AsyncNotifierProvider<CameraNotifier, CameraState>(CameraNotifier.new);