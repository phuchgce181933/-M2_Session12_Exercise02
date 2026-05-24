public class NetworkDevice extends Asset {

    private int numberOfPorts;

    public NetworkDevice(
            String assetCode,
            String name,
            double purchasePrice,
            int numberOfPorts
    ) {

        super(assetCode, name, purchasePrice);

        this.numberOfPorts = numberOfPorts;
    }

    // Khấu hao 10%
    @Override
    public double getMarketValue() {
        return purchasePrice * 0.9;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("Số cổng: " + numberOfPorts);
        System.out.println("Loại: Thiết bị mạng");
        System.out.println("Giá trị hiện tại: " + getMarketValue());
    }
}