package com.ak.service;

import com.ak.domain.StoreStatus;
import com.ak.exceptions.UserException;
import com.ak.modal.Store;
import com.ak.modal.User;
import com.ak.payload.dto.StoreDTO;

import java.util.List;

public interface StoreService {

    StoreDTO createStore(StoreDTO storeDto, User user);
    StoreDTO getStoreById(long id) throws Exception;
    List<StoreDTO> getAllStores();
    Store getStoreByAdmin() throws UserException;
    StoreDTO updateStore(Long id, StoreDTO storeDto) throws Exception;
    void deleteStore(Long id) throws UserException;
    StoreDTO getStoreByEmployee() throws UserException;

    StoreDTO moderateStore(Long id, StoreStatus status) throws Exception;

}
