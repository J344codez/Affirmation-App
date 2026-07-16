import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class sConfidence extends Topic {

    public sConfidence(){

    }

    @Override

    public String affirm(){
        try{
            List<String> ConAff = Files.readAllLines(Paths.get("affirmations/confidence.txt"));

            Random random = new Random();

            return ConAff.get(random.nextInt(ConAff.size()));

        }catch (IOException e){
            return "Unable to load affirmations.";
        }
    }
}

