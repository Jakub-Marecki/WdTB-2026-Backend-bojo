package pl.wsb.bojo.customer.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bojo.customer.entity.Customer;
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
