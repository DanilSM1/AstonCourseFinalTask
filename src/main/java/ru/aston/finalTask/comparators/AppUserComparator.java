package ru.aston.finalTask.comparators;
import ru.aston.sorting.model.AppUser;
import java.util.Comparator;

public class AppUserComparator implements Comparator<AppUser> {

    @Override
    public int compare(AppUser user1, AppUser user2) {
        return Comparator
                .comparing(AppUser::name)
                .thenComparing(AppUser::email)
                .thenComparing(AppUser::password)
                .compare(user1, user2);
    }
}
