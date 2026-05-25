package io.github.lvyahui8.spring.autoconfigure;

import io.github.lvyahui8.spring.aggregate.config.RuntimeSettings;
import io.github.lvyahui8.spring.aggregate.facade.DataBeanAggregateQueryFacade;
import io.github.lvyahui8.spring.aggregate.facade.impl.DataBeanAggregateQueryFacadeImpl;
import io.github.lvyahui8.spring.aggregate.interceptor.AggregateQueryInterceptor;
import io.github.lvyahui8.spring.aggregate.interceptor.AggregateQueryInterceptorChain;
import io.github.lvyahui8.spring.aggregate.interceptor.impl.AggregateQueryInterceptorChainImpl;
import io.github.lvyahui8.spring.aggregate.model.DataConsumeDefinition;
import io.github.lvyahui8.spring.aggregate.model.DataProvideDefinition;
import io.github.lvyahui8.spring.aggregate.repository.DataProviderRepository;
import io.github.lvyahui8.spring.aggregate.repository.impl.DataProviderRepositoryImpl;
import io.github.lvyahui8.spring.aggregate.service.DataBeanAggregateService;
import io.github.lvyahui8.spring.aggregate.service.impl.DataBeanAggregateServiceImpl;
import io.github.lvyahui8.spring.aggregate.service.impl.ProviderServiceImpl;
import io.github.lvyahui8.spring.aggregate.util.DefinitionUtils;
import io.github.lvyahui8.spring.annotation.DataProvider;
import io.github.lvyahui8.spring.facade.FacadeInitializer;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.reflections.Reflections;
import org.reflections.scanners.MethodAnnotationsScanner;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.concurrent.CustomizableThreadFactory;
import org.springframework.util.Assert;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/5/31 23:28
 */
@Configuration
@EnableConfigurationProperties(BeanAggregateProperties.class)
@Slf4j
public class BeanAggregateAutoConfiguration implements ApplicationContextAware {

    private ApplicationContext applicationContext;

    @Autowired
    private BeanAggregateProperties properties;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    @ConditionalOnMissingBean
    public DataBeanAggregateQueryFacade dataBeanAggregateQueryFacade(@Qualifier("dataProviderRepository") DataProviderRepository dataProviderRepository) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkCycle(Map<String, Set<String>> graphAdjMap) {
        Map<String, Integer> visitStatusMap = new HashMap<>(graphAdjMap.size() * 2);
        for (Map.Entry<String, Set<String>> item : graphAdjMap.entrySet()) {
            if (visitStatusMap.containsKey(item.getKey())) {
                continue;
            }
            dfs(graphAdjMap, visitStatusMap, item.getKey());
        }
    }

    private void dfs(Map<String, Set<String>> graphAdjMap, Map<String, Integer> visitStatusMap, String node) {
        if (visitStatusMap.containsKey(node)) {
            if (visitStatusMap.get(node) == 1) {
                List<String> relatedNodes = new ArrayList<>();
                for (Map.Entry<String, Integer> item : visitStatusMap.entrySet()) {
                    if (item.getValue() == 1) {
                        relatedNodes.add(item.getKey());
                    }
                }
                throw new IllegalStateException("There are loops in the dependency graph. Related nodes:" + StringUtils.join(relatedNodes));
            }
            return;
        }
        visitStatusMap.put(node, 1);
        log.info("visited:{}", node);
        for (String relateNode : graphAdjMap.get(node)) {
            dfs(graphAdjMap, visitStatusMap, relateNode);
        }
        visitStatusMap.put(node, 2);
    }

    @Bean
    @ConditionalOnMissingBean
    public DataBeanAggregateService dataBeanAggregateQueryService(@Qualifier("dataProviderRepository") DataProviderRepository dataProviderRepository) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 允许用户自定义线程池
     *
     * @return 线程池服务
     */
    @Bean(name = "aggregateExecutorService")
    @ConditionalOnMissingBean(name = "aggregateExecutorService", value = ExecutorService.class)
    public ExecutorService aggregateExecutorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 允许用户自定义provider存储
     *
     * @return  provider数据仓库
     */
    @Bean(name = "dataProviderRepository")
    @ConditionalOnMissingBean(DataProviderRepository.class)
    public DataProviderRepository dataProviderRepository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(name = "aggregateQueryInterceptorChain")
    @ConditionalOnMissingBean(AggregateQueryInterceptorChain.class)
    public AggregateQueryInterceptorChain aggregateQueryInterceptorChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
