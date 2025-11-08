package fa25.SE190573.config;

import fa25.SE190573.entity.Role;
import fa25.SE190573.entity.computers;
import fa25.SE190573.entity.manufacturers;
import fa25.SE190573.entity.users;
import fa25.SE190573.repository.computersRepository;
import fa25.SE190573.repository.manufacturersRepository;
import fa25.SE190573.repository.usersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInit implements CommandLineRunner {
    private usersRepository usersRepository;
    private manufacturersRepository manufacturersRepository;
    private computersRepository computersRepository;

    @Autowired
    public DataInit(usersRepository usersRepository, manufacturersRepository manufacturersRepository, computersRepository computersRepository) {
        this.usersRepository = usersRepository;
        this.manufacturersRepository = manufacturersRepository;
        this.computersRepository = computersRepository;
    }

    public void run(String... args) throws Exception {
        usersRepository.save(new users("admin@laptopshop.com", "@1", Role.Admin));
        usersRepository.save(new users("staff@laptopshop.com", "@2", Role.Staff));
        usersRepository.save(new users("member@laptopshop.com", "@3", Role.Member));

        manufacturers Dell = manufacturersRepository.save(new manufacturers("Dell", "USA"));
        manufacturers Lenovo = manufacturersRepository.save(new manufacturers("Lenovo", "China"));
        manufacturers HP = manufacturersRepository.save(new manufacturers("HP", "USA"));

        computersRepository.save(new computers("XPS 13", "Ultrabook", 2023, 1299.99, Dell));
        computersRepository.save(new computers("ThinkPad X1 Carbon", "Business Laptop", 2023, 1499.99, Lenovo));
        computersRepository.save(new computers("Pavilion 15", "Consumer Laptop", 2022, 699.99, HP));
        computersRepository.save(new computers("Inspiron 14", "Budget Laptop", 2023, 549.99, Dell));

    }
}
