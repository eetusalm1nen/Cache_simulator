public class Simulator {
    public static void main(String[] args) {
        DRAM dram = new DRAM(); // generating new DRAM object
        Cache cache = new Cache(dram); // generating new Cache object
        CPU cpu = new CPU(cache); // generating new CPU object

    cpu.accessMemory(0, 10, 0); // reading address 10 (MISS)
    cpu.accessMemory(1, 10, 55); // writing 55 to address 10 (HIT)
    cpu.accessMemory(0, 10, 0); // reading address 10 (HIT)
    cpu.accessMemory(1, 10, 223); // writing 223 to address 10 (HIT)
    cpu.accessMemory(0, 10, 0);
    cpu.accessMemory(1, 26, 1);
    }
    
}
class Cache{  
    int[] dataStore = new int[16]; // stored data (16bytes)
    int[] tagStore = new int[16]; // tag for the dram-block sotred in cache
    boolean[] validBits = new boolean[16]; // testing if the block is already in use
    DRAM dram;  


    public Cache(DRAM dram) {
        this.dram = dram;
    }

    public int readData(int address) {
        int index = address % 16; // Cache-block
        int tag = address / 16; // DRAM-block


        if (validBits[index] && tagStore[index] == tag) {
            System.out.println("Address " + address + " HIT");
            return dataStore[index];

        } else {
            System.out.println("Address " + address + " MISS");

            int data = dram.readData(address); // Search from DRAM
            dataStore[index] = data;
            tagStore[index] = tag;
            validBits[index] = true;
            return data;
        }
    }

    public void writeData(int address, int data) {
        int index = address % 16; // Cache-block
        int tag = address / 16; // DRAM-block
    

        if (validBits[index] && tagStore[index] == tag) {
            System.out.println("Address " + address + " HIT");
        } else {
            System.out.println("Address " + address + " MISS");
            tagStore[index] = tag;
            validBits[index] = true;
        }

        // Cache and DRAM update
        dataStore[index] = data;
        dram.writeData(address, data);
    }

}
class DRAM{
    int[] memory = new int[64]; // DRAM has only storage

    public int readData (int address){
        return memory[address]; // read from DRAM
    }

    public void writeData (int address, int data){
        memory [address] = data; // write to the DRAM
    }

}
class CPU{
    Cache cache;
    DRAM dram;

    // the path for CPU to reach Cache (and DRAM)
    public CPU(Cache cache) {
        this.cache = cache;
        
    }

    // main method for the CPU to make request to access memories
    public void accessMemory(int readWrite, int address, int dataOut) {
        // readWrite = 0 (read) or 1 (write)

        if (readWrite == 0) {
            int data = cache.readData(address);
            System.out.println("CPU read from address " + address + ": " + data);
        } else {
            cache.writeData(address, dataOut);
            System.out.println("CPU wrote " + dataOut + " to address " + address);
        }
    }

}
