package util;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Address;

import java.io.FileWriter;
import java.io.IOException;

public class AddressFileWriter {

    public void writeOnFile(Address address) throws IOException {
        FileWriter fileWriter = new FileWriter("address.json");
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY)
                .setPrettyPrinting()
                .create();
        fileWriter.write(gson.toJson(address));
        System.out.println("Endereço escrito em address.json");
        fileWriter.close();
    }
}
