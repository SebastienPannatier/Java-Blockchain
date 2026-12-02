import com.google.gson.GsonBuilder;

import java.util.ArrayList;

public class blockchain {

    public static ArrayList<Block> blockChain = new ArrayList<Block>();
    public static int miningDifficulty = 5;

    public static void main(String[] args) {
        blockChain.add(new Block("Hi, I'm the first block", "0"));
        System.out.println("Trying to Mine block 1... ");
        blockChain.getLast().mineBlock(miningDifficulty);

        blockChain.add(new Block("Hey, I'm the second block", blockChain.getLast().hash));
        System.out.println("Trying to Mine block 2... ");
        blockChain.getLast().mineBlock(miningDifficulty);

        blockChain.add(new Block("Hey, I'm the third block", blockChain.getLast().hash));
        System.out.println("Trying to Mine block 3... ");
        blockChain.getLast().mineBlock(miningDifficulty);

        System.out.println("\nBlockchain is Valid: " + isChainValid());

        String blockchainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockChain);
        System.out.println("\nThe block chain: ");
        System.out.println(blockchainJson);
    }

    public static boolean isChainValid(){
        Block currentBlock;
        Block previousBlock;

        for(int i = 1; i<blockChain.size(); i++){
            currentBlock = blockChain.get(i);
            previousBlock = blockchain.blockChain.get(i-1);
            String hashTarget = new String(new char[miningDifficulty]).replace('\0', '0');

            //compare registered hash and calculated hash:
            if(!currentBlock.hash.equals(currentBlock.calculateHash())){
                System.out.println("Current Hashes not equal");
                return false;
            }

            //compare previous hash and registered previous hash
            if(!previousBlock.hash.equals(currentBlock.previousHash)){
                System.out.println("Previous Hashes not equal");
                return false;
            }

            //check if hash is solved
            if(!currentBlock.hash.substring( 0, miningDifficulty).equals(hashTarget)) {
                System.out.println("This block hasn't been mined");
                return false;
            }
        }
        return true;
    }
}
