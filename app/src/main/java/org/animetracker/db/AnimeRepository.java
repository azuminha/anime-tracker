package org.animetracker.db;

import java.util.Collections;
import java.util.List;

import org.animetracker.config.Settings;
import org.animetracker.model.Anime;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class AnimeRepository {
    private SessionFactory factory;

    public AnimeRepository() {
        this.factory = Settings.factory;
    }

    public void updateEpisodeByAnilistId(int anilistId, int currentEpisode) {
        String hql = "UPDATE AnimeModel a SET a.currentEpisode = :episode WHERE a.anilistId = :anilistId";
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.createMutationQuery(hql)
                    .setParameter("episode", currentEpisode)
                    .setParameter("anilistId", anilistId)
                    .executeUpdate();
            tx.commit();
        } catch (Exception e) {
            System.err.println("Erro ao buscar por AniList ID: " + e.getMessage());
        }
    }

    public Long saveAnime(Anime anime) {
        // TODO: mudar para um builder
        AnimeModel animeModel = new AnimeModel(
                anime.animeName(),
                anime.totalEpisodes(),
                anime.currentEpisode(),
                anime.anilistID(),
                anime.path(),
                anime.status(),
                anime.season(),
                anime.duration());
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(animeModel);
            tx.commit();
        }
        return animeModel.getUuid();
    }

    public Anime findByAnilistId(int anilistId) {
        String hql = "FROM AnimeModel a WHERE a.anilistId = :search";
        try (Session session = factory.openSession()) {
            AnimeModel animeModel = session.createQuery(hql, AnimeModel.class)
                    .setParameter("search", anilistId)
                    .uniqueResult();

            if (animeModel == null)
                return null;

            return AnimeRepository.mapModel(animeModel);
        } catch (Exception e) {
            System.err.println("Erro ao buscar por AniList ID: " + e.getMessage());
            return null;
        }
    }

    public List<Anime> getAll() {
        String hql = "FROM AnimeModel";
        try (Session session = factory.openSession()) {
            List<AnimeModel> animes = session.createQuery(hql, AnimeModel.class).getResultList();
            List<Anime> ret = animes.stream().map(anime -> AnimeRepository.mapModel(anime)).toList();
            return ret;
        } catch (Exception e) {
            System.err.println("Erro ao buscar animes: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    static Anime mapModel(AnimeModel animeModel) {
        return new Anime(
                animeModel.getName(),
                animeModel.getAnilistId(),
                animeModel.getEpisodes(),
                "MediaStatus",
                animeModel.getCurrentEpisode(),
                animeModel.getPath(),
                animeModel.getStatus(),
                animeModel.getSeason(),
                animeModel.getDuration());
    }
}
