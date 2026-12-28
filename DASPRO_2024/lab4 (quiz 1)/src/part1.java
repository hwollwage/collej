public class part1 {
    public static void main(String[] args) {

        System.out.println("Welcome to Suniclo");
        System.out.println("==============================");
        System.out.println("Purchased Items");
        System.out.println("------------------------------");
        
        String[] itemNames = {
            "\n1. Men Oversize T-shirt Black L",
            "2. Airismi Polkadot Kids Sock",
            "3. Unisex Casual Cap Cream",
            "4. Unisex Windbreaker Jacket Purple L",
            "5. Men Heatechy Jogger Pants L",
            "6. Women Casual Blazer Navy M",
            "7. Women Ripped Jeans Casual Cut Navy M"
        };
        
        double[] itemPrices = {
            300000.00,
            150000.00,
            200000.00,
            350000.00,
            500000.00,
            800000.00,
            1200000.00
        };

        double totalPurchase = 0;
        for (double price : itemPrices) {
            totalPurchase += price;
        }

        double discountPercentage = 0;

        if (totalPurchase < 200001) {
            discountPercentage = 0;
        } else if (totalPurchase < 500001) {
            discountPercentage = 0.05; // 5%
        } else if (totalPurchase < 750001) {
            discountPercentage = 0.10; // 10%
        } else if (totalPurchase < 1000001) {
            discountPercentage = 0.15; // 15%
        } else {
            discountPercentage = 0.175; // 17.5%
        }

        double discountAmount = totalPurchase * discountPercentage;

        double finalPrice = totalPurchase - discountAmount;

        for (int i = 0; i < itemNames.length; i++) {
            System.out.println(itemNames[i] + ": IDR " + itemPrices[i]);
        }
        System.out.println("------------------------------");
        System.out.println("\nTotal : IDR " + totalPurchase);
        System.out.println("Discount : IDR " + discountAmount);
        System.out.println("Grand Toal: IDR " + finalPrice);
    }
}
