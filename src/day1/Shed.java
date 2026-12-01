package day1;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

public class Shed {
    private HashMap<Integer, Integer> contraptions;

    public HashMap<Integer, Integer> getContraptions() {
        return contraptions;
    }

    public void setContraptions(HashMap<Integer, Integer> contraptions) {
        this.contraptions = contraptions;
    }

    public int calculateProductFromEntries( Function<HashMap<Integer, Integer>, Integer> keyFinder) {
        var product = 1;
        for(int i = 0; i <3 ;i++){
            var productKey = keyFinder.apply(getContraptions());
            product = product * productKey;
            getContraptions().remove(productKey);
        }

        return product;
    }

    public int findKey(Function<Stream<Map.Entry<Integer,Integer>>, Optional<Map.Entry<Integer,Integer>>> keyOperator) {
        return keyOperator.apply(getContraptions().entrySet().stream()).map(Map.Entry::getKey).orElseThrow();
    }
}
