package com.hdc.service.impl;

public interface IBaseDao<K,T> {
    K insert(K t);

    int markForDelete(K id);

    int updateById(T id, K t);

    K getById(K id);
}
