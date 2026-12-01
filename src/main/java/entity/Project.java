package entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a user's crochet project.
 * Stores project information, progress, pattern URL,
 * and the yarn associated with the project.
 *
 * @author Katie Schmidt
 */
@Entity
@Table(name = "project_log")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "project")
    private String project;

    @Column(name = "project_description")
    private String projectDescription;

    @Column(name = "progress")
    private String progress;

    @Column(name = "pattern_url")
    private String patternUrl;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "project_yarn",
            joinColumns = @JoinColumn(name = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "yarn_id")
    )
    private Set<Yarn> yarns = new HashSet<>();

    /**
     * Instantiates a new project.
     */
    public Project() {
    }

    /**
     * Gets the project ID.
     *
     * @return the project ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the project ID.
     *
     * @param id the project ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the project name.
     *
     * @return the project name
     */
    public String getProject() {
        return project;
    }

    /**
     * Sets the project name.
     *
     * @param project the project name
     */
    public void setProject(String project) {
        this.project = project;
    }

    /**
     * Gets the project description.
     *
     * @return the project description
     */
    public String getProjectDescription() {
        return projectDescription;
    }

    /**
     * Sets the project description.
     *
     * @param projectDescription the project description
     */
    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    /**
     * Gets the current progress of the project.
     *
     * @return the project progress
     */
    public String getProgress() {
        return progress;
    }

    /**
     * Sets the current progress of the project.
     *
     * @param progress the project progress
     */
    public void setProgress(String progress) {
        this.progress = progress;
    }

    /**
     * Gets the user who owns the project.
     *
     * @return the project owner
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the user who owns the project.
     *
     * @param user the project owner
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the yarn associated with the project.
     *
     * @return the set of associated yarn
     */
    public Set<Yarn> getYarns() {
        return yarns;
    }

    /**
     * Sets the yarn associated with the project.
     *
     * @param yarns the set of associated yarn
     */
    public void setYarns(Set<Yarn> yarns) {
        this.yarns = yarns;
    }

    /**
     * Gets the URL of the crochet pattern.
     *
     * @return the pattern URL
     */
    public String getPatternUrl() {
        return patternUrl;
    }

    /**
     * Sets the URL of the crochet pattern.
     *
     * @param patternUrl the pattern URL
     */
    public void setPatternUrl(String patternUrl) {
        this.patternUrl = patternUrl;
    }
}