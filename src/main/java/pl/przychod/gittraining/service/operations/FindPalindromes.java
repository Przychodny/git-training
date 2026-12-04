package pl.przychod.gittraining.service.operations;

import lombok.experimental.UtilityClass;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;

import java.util.List;
import java.util.Objects;

import static pl.przychod.gittraining.service.operations.StringOperationSupport.strings;

@UtilityClass
public class FindPalindromes {

    //Napisz metodę, która dla przekazanej listy Stringów zwróci te, które są palindromami.

    public static Response<List<String>> findPalindromes(Request<?> request) {
        List<String> palindromes = strings(request)
                .filter(Objects::nonNull)
                .filter(FindPalindromes::isPalindrome)
                .toList();
        return new Response<>(palindromes);
    }

    private static boolean isPalindrome(String word) {
        StringBuilder reverseWord = new StringBuilder(word).reverse();
        return reverseWord.toString().equals(word);
    }
}
