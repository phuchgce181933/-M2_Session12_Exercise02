import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<Asset> assetList = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            showMenu();

            choice = inputInt("Nhập lựa chọn: ");

            switch (choice) {

                case 1:
                    addAsset();
                    break;

                case 2:
                    reportAssets();
                    break;

                case 3:
                    searchMenu();
                    break;

                case 4:
                    updatePrice();
                    break;

                case 5:
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }

    // MENU
    public static void showMenu() {

        System.out.println("\n========= TECH ASSET =========");
        System.out.println("1. Nhập tài sản");
        System.out.println("2. Xuất báo cáo");
        System.out.println("3. Tìm kiếm");
        System.out.println("4. Sửa giá mua");
        System.out.println("5. Thoát");
    }

    // ADD
    public static void addAsset() {

        System.out.println("\n1. Máy tính");
        System.out.println("2. Thiết bị mạng");

        int type = inputInt("Chọn loại: ");

        String code = inputString("Nhập mã tài sản: ");
        String name = inputString("Nhập tên tài sản: ");
        double price = inputDouble("Nhập giá mua: ");

        switch (type) {

            case 1:

                String ram = inputString("Nhập RAM: ");
                String cpu = inputString("Nhập CPU: ");

                Computer computer = new Computer(
                        code,
                        name,
                        price,
                        ram,
                        cpu
                );

                assetList.add(computer);

                System.out.println("Đã thêm máy tính!");
                break;

            case 2:

                int ports = inputInt("Nhập số cổng: ");

                NetworkDevice device = new NetworkDevice(
                        code,
                        name,
                        price,
                        ports
                );

                assetList.add(device);

                System.out.println("Đã thêm thiết bị mạng!");
                break;

            default:
                System.out.println("Loại không hợp lệ!");
        }
    }

    // REPORT
    public static void reportAssets() {

        if (assetList.isEmpty()) {

            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.println("\n========= DANH SÁCH TÀI SẢN =========");

        for (Asset asset : assetList) {

            asset.displayInfo();

            // Polymorphism
            showValue(asset);

            System.out.println("--------------------------------");
        }
    }

    // POLYMORPHISM
    public static void showValue(Asset a) {

        System.out.println(
                "Giá trị sau khấu hao: " +
                        a.getMarketValue()
        );
    }

    // SEARCH MENU
    public static void searchMenu() {

        System.out.println("\n1. Tìm theo mã");
        System.out.println("2. Tìm theo giá lớn hơn");

        int choice = inputInt("Chọn: ");

        switch (choice) {

            case 1:

                String code = inputString("Nhập mã cần tìm: ");

                Asset found = search(code);

                if (found != null) {

                    found.displayInfo();

                } else {

                    System.out.println("Không tìm thấy!");
                }

                break;

            case 2:

                double price = inputDouble("Nhập mức giá: ");

                search(price);

                break;

            default:
                System.out.println("Không hợp lệ!");
        }
    }

    // OVERLOADING SEARCH BY CODE
    public static Asset search(String assetCode) {

        for (Asset asset : assetList) {

            if (asset.getAssetCode().equalsIgnoreCase(assetCode)) {
                return asset;
            }
        }

        return null;
    }

    // OVERLOADING SEARCH BY PRICE
    public static void search(double minPrice) {

        boolean found = false;

        for (Asset asset : assetList) {

            if (asset.getPurchasePrice() > minPrice) {

                asset.displayInfo();

                System.out.println("----------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có tài sản phù hợp!");
        }
    }

    // UPDATE PRICE
    public static void updatePrice() {

        String code = inputString("Nhập mã tài sản: ");

        Asset found = search(code);

        if (found == null) {

            System.out.println("Không tìm thấy!");
            return;
        }

        double newPrice = inputDouble("Nhập giá mới: ");

        found.setPurchasePrice(newPrice);

        System.out.println("Cập nhật thành công!");
    }

    // INPUT STRING
    public static String inputString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    // INPUT INT
    public static int inputInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    // INPUT DOUBLE
    public static double inputDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số!");
            }
        }
    }
}