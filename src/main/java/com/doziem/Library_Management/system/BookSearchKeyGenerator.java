package com.doziem.Library_Management.system;

import com.doziem.Library_Management.payload.request.BookSearchRequest;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Component("bookSearchKeyGenerator")
public class BookSearchKeyGenerator implements KeyGenerator {

    @Override
    public Object generate(
            Object target,
            Method method,
            Object... params) {

        BookSearchRequest request = (BookSearchRequest) params[0];

        return String.join(":",
                normalize(request.getGenreId()),
                normalize(request.getSearchTerms()),
                String.valueOf(request.getPage()),
                String.valueOf(request.getSize()),
                normalize(request.getSortBy())
        );
    }

    private String normalize(String value) {
        return value == null || value.isBlank()
                ? "all"
                : value.trim().toLowerCase();
    }
}
