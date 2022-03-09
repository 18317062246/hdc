package com.hdc.service.impl;

import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public interface IBaseDao<K,T> {
    K insert(K t) throws BadHanyuPinyinOutputFormatCombination;

    Integer markForDelete(T t);

    Integer updateById(K t) throws BadHanyuPinyinOutputFormatCombination;

    K getById(T t);
}
