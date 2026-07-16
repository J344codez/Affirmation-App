import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class Peace extends Topic {

    public Peace(){

    }

    @Override

    public String affirm(){
        try{
            List<String> PeaAff = Files.readAllLines(Paths.get("affirmations/peace.txt"));

            Random random = new Random();

            return PeaAff.get(random.nextInt(PeaAff.size()));

        }catch (IOException e){
            return "Unable to load affirmations.";
        }
    }
}

