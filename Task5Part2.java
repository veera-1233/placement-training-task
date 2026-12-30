import java.util.Scanner;

class Warehouse {
    int capacity;
    int currentStock;
    int successfulDeliveries = 0;
    int rejectedDeliveries = 0;

    Warehouse(int capacity, int currentStock) {
        this.capacity = capacity;
        this.currentStock = currentStock;
    }

    int getAvailableSpace() {
        return capacity - currentStock;
    }

    boolean addStock(int quantity) {
        if (quantity <= getAvailableSpace()) {
            currentStock += quantity;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }

    boolean addStock(int boxes, int productsPerBox) {
        long total = (long) boxes * productsPerBox;

        if (total <= getAvailableSpace()) {
            currentStock += (int) total;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }

    boolean addStock(int[] quantities) {
        long total = 0;

        for (int quantity : quantities) {
            total += quantity;
        }

        if (total <= getAvailableSpace()) {
            currentStock += (int) total;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }

    void displaySummary() {
        System.out.println(currentStock);
        System.out.println(getAvailableSpace());
        System.out.println(successfulDeliveries + " " + rejectedDeliveries);
    }
}

public class Task5Part2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int capacity = sc.nextInt();
        int stock = sc.nextInt();
        Warehouse obj = new Warehouse(capacity, stock);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int type = sc.nextInt();
            boolean result = false;

            switch (type) {
                case 1:
                    int quantity = sc.nextInt();
                    result = obj.addStock(quantity);
                    break;

                case 2:
                    int boxes = sc.nextInt();
                    int products = sc.nextInt();
                    result = obj.addStock(boxes, products);
                    break;

                case 3:
                    int k = sc.nextInt();
                    int[] arr = new int[k];
                    for (int j = 0; j < k; j++) {
                        arr[j] = sc.nextInt();
                    }
                    result = obj.addStock(arr);
                    break;
            }

            System.out.println(result ? "Accepted" : "Rejected");
        }

        obj.displaySummary();
    }
}
