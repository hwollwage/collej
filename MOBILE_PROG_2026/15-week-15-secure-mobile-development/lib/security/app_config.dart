class AppConfig {
  const AppConfig._();

  static const apiBaseUrl = String.fromEnvironment(
    'API_BASE_URL',
    defaultValue: 'https://staging.example.ac.id',
  );

  static const isProduction = bool.fromEnvironment('IS_PRODUCTION');
}
