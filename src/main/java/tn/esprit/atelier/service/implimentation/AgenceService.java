package tn.esprit.atelier.service.implimentation;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier.domaine.Agence;
import tn.esprit.atelier.repository.IagenceRepository;
import tn.esprit.atelier.service.IagenceService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceService implements IagenceService {
    private final IagenceRepository iagenceRepository;

    @Override
    public Agence createAgence(Agence agence) {
        return iagenceRepository.save(agence);
    }



    @Override
    public Agence updateAgence(Long idAgence,Agence agence){
        agence.setIdAgence(idAgence);
        return iagenceRepository.save(agence);
    }
    @Override
    public Agence getAgence(Long idAgence){
        return iagenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agence not found"));
    }
    @Override
    public List<Agence> getAllAgence(){
        return iagenceRepository.findAll();
    }
}
