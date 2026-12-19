package com.balance.model.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CacheService {


    private final CacheManager cacheManager;



    public void put(
            String cacheName,
            String key,
            Object value
    ){


        Cache cache =
                cacheManager.getCache(cacheName);


        if(cache != null){

            cache.put(
                    key,
                    value
            );
        }

    }



    public <T> T get(
            String cacheName,
            String key,
            Class<T> type
    ){


        Cache cache =
                cacheManager.getCache(cacheName);


        if(cache == null){
            return null;
        }


        Cache.ValueWrapper wrapper =
                cache.get(key);


        if(wrapper == null){
            return null;
        }


        return type.cast(
                wrapper.get()
        );

    }




    public void remove(
            String cacheName,
            String key
    ){

        Cache cache =
                cacheManager.getCache(cacheName);


        if(cache != null){

            cache.evict(key);

        }

    }



    public void clear(
            String cacheName
    ){

        Cache cache =
                cacheManager.getCache(cacheName);


        if(cache != null){

            cache.clear();

        }

    }

}
