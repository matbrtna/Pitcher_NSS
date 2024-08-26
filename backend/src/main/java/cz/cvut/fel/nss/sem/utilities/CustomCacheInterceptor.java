//package cz.cvut.fel.nss.sem.utilities;
//
//import org.springframework.cache.Cache;
//import org.springframework.cache.Cache.ValueWrapper;
//import org.springframework.cache.interceptor.CacheInterceptor;
//import org.springframework.cache.interceptor.CacheOperationInvocationContext;
//import org.springframework.cache.interceptor.CacheOperationInvoker;
//import org.springframework.cache.interceptor.CacheOperationInvoker;
//import org.springframework.cache.interceptor.CacheOperationContext;
//
//public class CustomCacheInterceptor extends CacheInterceptor {
//
//    @Override
//    protected Object invokeOperation(CacheOperationInvoker invoker,
//                                     CacheOperationInvocationContext<?> context) {
//        Cache cache = resolveCache(context);
//        Object key = getKey(context);
//        ValueWrapper valueWrapper = cache.get(key);
//
//        if (valueWrapper != null) {
//            System.out.println("Cache hit for key: " + key);
//            return valueWrapper.get();
//        } else {
//            System.out.println("Cache miss for key: " + key);
//            return invoker.invoke();
//        }
//    }
//}
