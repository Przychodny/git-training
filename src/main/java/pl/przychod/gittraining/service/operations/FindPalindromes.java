package pl.przychod.gittraining.service.operations;

import org.springframework.stereotype.Service;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;

import java.util.List;
import java.util.Objects;

import static pl.przychod.gittraining.service.operations.StringOperationSupport.strings;

@Service("find-palindromes")
public class FindPalindromes implements StringOperation {

    @Override
    public Response<?> execute(Request<?> request) {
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
