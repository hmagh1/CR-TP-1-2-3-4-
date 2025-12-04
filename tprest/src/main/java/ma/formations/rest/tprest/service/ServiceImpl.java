package ma.formations.rest.tprest.service;

import lombok.AllArgsConstructor;
import ma.formations.rest.tprest.dao.IDao;
import ma.formations.rest.tprest.domaine.ArticleConverter;
import ma.formations.rest.tprest.domaine.ArticleDTO;
import ma.formations.rest.tprest.service.exception.BusinessException;
import ma.formations.rest.tprest.service.model.Article;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceImpl implements IService {

    private final IDao dao;

    @Override
    public ArticleDTO getById(Long id) {
        Article article = dao.findById(id);
        if (article == null)
            throw new BusinessException("no article with id=" + id + " exist");

        return ArticleConverter.toDTO(article);
    }

    @Override
    public List<ArticleDTO> getAll() {
        return ArticleConverter.toDTOs(dao.findAll());
    }

    @Override
    public void create(ArticleDTO dto) {
        if (dto.getId() == null) {
            dao.save(ArticleConverter.toBO(dto));
            return;
        }

        boolean exists = dao.findAll()
                .stream()
                .anyMatch(a -> a.getId().equals(dto.getId()));

        if (exists)
            throw new BusinessException("Article with Id=" + dto.getId() + " already exists");

        dao.save(ArticleConverter.toBO(dto));
    }

    @Override
    public void update(Long id, ArticleDTO dto) {
        if (id == null)
            throw new BusinessException("Article id must not be null");

        dao.findAll().stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BusinessException("No article with id=" + id));

        dto.setId(id);
        dao.save(ArticleConverter.toBO(dto));
    }

    @Override
    public void deleteById(Long id) {
        Article article = dao.findById(id);
        if (article == null)
            throw new BusinessException("No article with id=" + id);

        dao.deleteById(id);
    }
}
