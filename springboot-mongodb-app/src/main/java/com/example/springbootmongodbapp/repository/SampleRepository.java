import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SampleRepository extends MongoRepository<SampleModel, String> {
    // Custom query methods can be defined here if needed
}