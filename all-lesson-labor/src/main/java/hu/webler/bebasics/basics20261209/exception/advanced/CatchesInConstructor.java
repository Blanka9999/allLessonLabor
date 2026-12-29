package hu.webler.bebasics.basics20261209.exception.advanced;

import hu.webler.bebasics.basics20261209.exception.advanced.exception.CustomException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CatchesInConstructor {
    private static final Logger log = LoggerFactory.getLogger(CatchesInConstructor.class);
    private String nemo;

    public CatchesInConstructor (String name) {
        try {
            if (name == null || name.isBlank()) {
                String message = String.format("Null/blank the name. It is: %s", name );
                throw new CustomException(message);
            }
            this.nemo = name;
            System.out.println("Hi there " + name);
        } catch (CustomException e) {
            log.warn("Konstruktorban elkapott hiba: {}", e.getMessage());
            this.nemo = "UNKNOWN";
            System.out.println("Hello Unknown (fallback by invalid name).");
        }
    }

    //getter
    public String getName() {
        return nemo;
    }

    //setter
    public void setName() {
        this.nemo = nemo;
    }

    @Override
    public String toString() {
        return "CatchesInConstructor{" + "name='" + nemo + '\'' + '}';
    }
}
