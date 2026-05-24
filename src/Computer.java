public class Computer extends Asset {

    private String ram;
    private String cpu;

    public Computer(
            String assetCode,
            String name,
            double purchasePrice,
            String ram,
            String cpu
    ) {

        super(assetCode, name, purchasePrice);

        this.ram = ram;
        this.cpu = cpu;
    }

    // Khấu hao 20%
    @Override
    public double getMarketValue() {
        return purchasePrice * 0.8;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("RAM: " + ram);
        System.out.println("CPU: " + cpu);
        System.out.println("Loại: Máy tính");
        System.out.println("Giá trị hiện tại: " + getMarketValue());
    }
}