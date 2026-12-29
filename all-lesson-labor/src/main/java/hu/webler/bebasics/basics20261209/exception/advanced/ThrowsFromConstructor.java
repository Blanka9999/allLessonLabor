package hu.webler.bebasics.basics20261209.exception.advanced;

import hu.webler.bebasics.basics20261209.exception.advanced.exception.CustomException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ThrowsFromConstructor {
    private static final Logger log = LoggerFactory.getLogger(ThrowsFromConstructor.class);
    private String nema;

    public ThrowsFromConstructor(String name) throws CustomException {
        if (name == null || name.isBlank()) {
            String message = String.format("Null/Blank the name. It is %s", name);
            log.info(message);
            throw new CustomException(message);
        }
        this.nema = name;
        System.out.println("Hi there " + name);
    }

    //getter
    public String getName() {
        return nema;
    }

    //setter
    public void setName() {
        this.nema = nema;
    }

    @Override
    public String toString() {
        return "ThrowsFromConstructor{" + "name='" + nema + '\'' + '}';
    }

}
