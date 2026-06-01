package org.example.exerciseday39.Service;

import lombok.RequiredArgsConstructor;
import org.example.exerciseday39.Api.ApiException;
import org.example.exerciseday39.DTO.In.AddressDTOIn;
import org.example.exerciseday39.DTO.Out.AddressDTOOut;
import org.example.exerciseday39.Model.Address;
import org.example.exerciseday39.Model.Teacher;
import org.example.exerciseday39.Repository.AddressRepository;
import org.example.exerciseday39.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<AddressDTOOut> getAllAddresses(){
        List<AddressDTOOut> addressDTOOut = new ArrayList<>();
        for(Address address: addressRepository.findAll()){
            addressDTOOut.add(convertToDTO(address));
        }
        return addressDTOOut;
    }

    public void addAddress(Integer teacherId, AddressDTOIn addressDTOIn){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if(teacher == null){
            throw new ApiException("Teacher not found");
        }
        Address address = new Address();
        address.setArea(addressDTOIn.getArea());
        address.setStreet(addressDTOIn.getStreet());
        address.setBuildingNumber(addressDTOIn.getBuildingNumber());

        address.setTeacher(teacher);
        addressRepository.save(address);
    }

    public void updateAddress(Integer id, AddressDTOIn addressDTOIn){
        Address oldAddress = addressRepository.findAddressById(id);
        if(oldAddress == null){
            throw new ApiException("Address not found");
        }
        oldAddress.setArea(addressDTOIn.getArea());
        oldAddress.setStreet(addressDTOIn.getStreet());
        oldAddress.setBuildingNumber(addressDTOIn.getBuildingNumber());
        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer id){
        Address oldAddress = addressRepository.findAddressById(id);
        if(oldAddress == null){
            throw new ApiException("Address not found");
        }
        Teacher teacher = teacherRepository.findTeacherById(id);
        teacher.setAddress(null);
        teacherRepository.save(teacher);
        addressRepository.delete(oldAddress);
    }

    public AddressDTOOut convertToDTO(Address address){
        return new AddressDTOOut(address.getArea(), address.getStreet(), address.getBuildingNumber());
    }
}
