class CPU{

    int price;

    class processor{
        int noc;
        String manu;

        static class RAM{
            int memory;
            String rManu;
        }
    }

    public static void main(String[] args) {

        CPU c1 = new CPU();
        c1.price=100;

        CPU.processor p1=c1.new processor();
        p1.noc=8;
        p1.manu="qwerty";

        CPU.processor.RAM r1 = new CPU.processor.RAM();
        r1.memory = 20;
        r1.rManu ="kuttappan";

        System.out.println("CPU Price: " + c1.price);
        System.out.println("Processor Cores: " + p1.noc);
        System.out.println("RAM Memory: " + r1.memory);
    }
}

