package com.hdc.service.impl;

public interface IBaseDao<K,T> {
    K Insert(K t);

    int MarkForDelete(K id);

    int UpdateById(T id, K t);

    K GetById(K id);
}
