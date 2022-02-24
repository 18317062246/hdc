package com.hdc.service.impl;

public interface IBaseDao<K,T> {
    K insert(K t);

    int markForDelete(T t);

    int updateById(K t);

    K getById(T t);
}
