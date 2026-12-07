package com.ksorigy.taskmanagementsystem.service.label;

import com.ksorigy.taskmanagementsystem.dto.label.LabelRequestDto;
import com.ksorigy.taskmanagementsystem.dto.label.LabelResponseDto;
import com.ksorigy.taskmanagementsystem.exception.EntityAlreadyExistsException;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.mapper.LabelMapper;
import com.ksorigy.taskmanagementsystem.model.Label;
import com.ksorigy.taskmanagementsystem.repository.label.LabelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LabelServiceImpl implements LabelService {
    private final LabelRepository labelRepository;
    private final LabelMapper labelMapper;

    @Override
    @Transactional
    public LabelResponseDto createLabel(LabelRequestDto requestDto) {
        if (labelRepository.existsByNameIgnoreCase(requestDto.getName())) {
            throw new EntityAlreadyExistsException(
                    "Label already exists: " + requestDto.getName());
        }
        Label label = labelMapper.toModel(requestDto);

        return labelMapper.toDto(labelRepository.save(label));
    }

    @Override
    public Page<LabelResponseDto> getAllLabels(Pageable pageable) {
        return labelRepository.findAll(pageable).map(labelMapper::toDto);
    }

    @Override
    public LabelResponseDto getLabelById(Long id) {
        Label label = labelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can`t find label by id: " + id
                ));
        return labelMapper.toDto(label);
    }

    @Override
    @Transactional
    public LabelResponseDto updateLabel(Long id, LabelRequestDto requestDto) {
        Label label = labelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can`t find label by id: " + id
                ));

        if (labelRepository.existsByNameIgnoreCaseAndIdNot(requestDto.getName(), id)) {
            throw new EntityAlreadyExistsException(
                    "Label already exists with name: " + requestDto.getName());
        }
        labelMapper.updateLabel(label, requestDto);
        return labelMapper.toDto(labelRepository.save(label));
    }

    @Override
    @Transactional
    public void deleteLabel(Long id) {
        if (!labelRepository.existsById(id)) {
            throw new EntityNotFoundException("Can`t find label by id: " + id);
        }
        labelRepository.deleteById(id);
    }
}
