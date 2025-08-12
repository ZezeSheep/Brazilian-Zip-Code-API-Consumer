import exception.InvalidZIPCodeException;
import integration.AddressIntegrationService;
import model.Address;
import util.AddressFileWriter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o seu CEP no formato (XXXXXXXX): "); // Enter your ZIP code

        String cep = scanner.next();

        AddressIntegrationService adressIntegrationService = new AddressIntegrationService();
        AddressFileWriter addressFileWriter = new AddressFileWriter();
        try {
            Address address = adressIntegrationService.getAdressFromZIPCode(cep);
            addressFileWriter.writeOnFile(address);
        } catch (InvalidZIPCodeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Não foi possível obter o endereço ou escrever no arquivo");
        }

    }

}