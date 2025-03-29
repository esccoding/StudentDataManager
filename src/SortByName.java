import java.util.Comparator;

public class SortByName implements Comparator {

    @Override
    public int compare(Object o1, Object o2){
        Student studentA = (Student) o1;
        Student studentB = (Student) o2;

        String nameA = studentA.getName();
        String nameB = studentB.getName();

        String shortestName;

        if (nameA.length() < nameB.length()) {
            shortestName = nameA;
        }
        else {
            shortestName = nameB;
        }

        for (int i = 0; i < shortestName.length(); i++) {
            char aFirstLetter = nameA.charAt(i);
            char bFirstLetter = nameB.charAt(i);

            if (aFirstLetter < bFirstLetter) {
                return -1;
            }
            else if (aFirstLetter > bFirstLetter) {
                return 1;
            }
        }
        return  0;
    }
}
