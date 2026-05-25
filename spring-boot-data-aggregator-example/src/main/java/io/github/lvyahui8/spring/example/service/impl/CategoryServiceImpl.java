package io.github.lvyahui8.spring.example.service.impl;

import io.github.lvyahui8.spring.annotation.DataConsumer;
import io.github.lvyahui8.spring.annotation.DataProvider;
import io.github.lvyahui8.spring.annotation.InvokeParameter;
import io.github.lvyahui8.spring.example.model.Category;
import io.github.lvyahui8.spring.example.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/6/28 23:38
 */
@Service
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    @DataProvider("rootCategory")
    @Override
    public Category getRootCategory(@DataConsumer("topCategoryNames") List<String> topCategoryNames, @InvokeParameter("categoryId") Long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DataProvider("categoryTitle")
    @Override
    public String getCategoryTitle(@DataConsumer("rootCategory") Category category, @DataConsumer("topCategoryNames") List<String> topCategoryNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DataProvider("topCategoryNames")
    @Override
    public List<String> getTopCategoryNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /// @DataProvider("cycleDependA")
    @Override
    public Object cycleDependA(@DataConsumer("cycleDependB") Object dependB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /// @DataProvider("cycleDependB")
    @Override
    public Object cycleDependB(@DataConsumer("cycleDependA") Object dependA) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
