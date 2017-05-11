package controller.interfaces;

import java.util.Optional;

public interface Check {

    Optional<Integer> checkObjects(String num);
    Optional<Integer> checkDays(String num);
    Optional<Integer> checkStudents(String num);
    Optional<Integer> checkIndex(String num);
    Optional<String> checkName(String str);
    Optional<String> checkUsers(String str);
    Optional<String> checkCardNumber(String str);
    Optional<String> checkCardDate(String num);
    Optional<Integer> checkCardCvc(String num);

}
