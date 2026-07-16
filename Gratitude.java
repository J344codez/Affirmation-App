import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class Gratitude extends Topic {

    public Gratitude(){

    }

    @Override

    public String affirm(){
        try{
            List<String> GroAff = Files.readAllLines(Paths.get("affirmations/gratitude.txt"));

            Random random = new Random();

            return GroAff.get(random.nextInt(GroAff.size()));

        }catch (IOException e){
            return "Unable to load affirmations.";
        }
    }
}

