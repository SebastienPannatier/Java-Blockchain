import com.google.gson.GsonBuilder;

import java.util.ArrayList;

public class blockchain {

    public static ArrayList<Block> blockChain = new ArrayList<Block>();

    public static void main(String[] args) {
        blockChain.add(new Block("Hi, I'm the first block", "0"));
        blockChain.add(new Block("Hey, I'm the second block", blockChain.getLast().hash));
        blockChain.add(new Block("Hey, I'm the third block", blockChain.getLast().hash));

        String blockchainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockChain);
        System.out.println(blockchainJson);
    }

    public static boolean isChainValid(){
        Block currentBlock;
        Block previousBlock;

        for(int i = 1; i<blockChain.size(); i++){
            currentBlock = blockChain.get(i);
            previousBlock = blockchain.blockChain.get(i-1);

            if(currentBlock.hash.equals(currentBlock.calculateHash())){
                System.out.println("Current Hashes not equal");
                return false;
            }

            if(!previousBlock.hash.equals(currentBlock.previousHash)){
                System.out.println("Previous Hashes not equal");
                return false;
            }
        }
        return true;
    }
}
