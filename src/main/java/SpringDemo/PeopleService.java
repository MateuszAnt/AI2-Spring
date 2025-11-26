package SpringDemo;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Scope;

import java.util.ArrayList;
import java.util.List;

@Service
//@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PeopleService {
    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<Person>();
        people.add(new Person("Mateusz", "Antoniewicz"));
        people.add(new Person("Adam", "Testowy"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int index) {
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(Person person, int index) {
        people.set(index, person);
    }

    public void removePerson(int index) {
        people.remove(index);
    }

}
