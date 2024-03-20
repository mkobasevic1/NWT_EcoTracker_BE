package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.dto.WasteCollectionDTO;
import com.nwt.wastecollectionmanagement.model.WasteCollection;
import com.nwt.wastecollectionmanagement.repository.WasteCollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
@Service
public class WasteCollectionService {

    @Autowired
    private WasteCollectionRepository wasteCollectionRepository;

    @Autowired
    private ModelMapper modelMapper;

    public WasteCollection createWasteCollection(WasteCollectionDTO wasteCollectionDTO) {
        // Convert WasteCollectionDTO to WasteCollection entity
        WasteCollection wasteCollection = modelMapper.map(wasteCollectionDTO, WasteCollection.class);

        // Save the WasteCollection entity
        return wasteCollectionRepository.save(wasteCollection);
    }

    public Iterable<WasteCollection> findAll(){
        return wasteCollectionRepository.findAll();
    }

    public WasteCollection getById(Long id){
        return wasteCollectionRepository.findById(id).orElse(null);
    }

    public WasteCollection update(Long id, WasteCollectionDTO wasteCollection){
        if (!wasteCollectionRepository.existsById(id)) {
            return null; // Handle case where waste collection with given ID doesn't exist
        }
        wasteCollection.setId(id);
        WasteCollection wc = modelMapper.map(wasteCollection, WasteCollection.class);
        return wasteCollectionRepository.save(wc);
    }

    public void delete(Long id){
        wasteCollectionRepository.deleteById(id);
    }
}