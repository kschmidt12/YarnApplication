DROP TABLE IF EXISTS project_yarn;
DROP TABLE IF EXISTS project_log;
DROP TABLE IF EXISTS yarn_log;
DROP TABLE IF EXISTS user;

CREATE TABLE user (
                      id INT NOT NULL AUTO_INCREMENT,
                      name VARCHAR(100),
                      email VARCHAR(255),
                      username VARCHAR(50),
                      password VARCHAR(255),
                      PRIMARY KEY (id)
);

CREATE TABLE yarn_log (
                          id INT NOT NULL AUTO_INCREMENT,
                          brand_name VARCHAR(50),
                          color VARCHAR(50),
                          yarn_amount INT,
                          yarn_size VARCHAR(50),
                          hook_size VARCHAR(50),
                          bought_from VARCHAR(50),
                          user_id INT,
                          PRIMARY KEY (id),
                          FOREIGN KEY (user_id) REFERENCES user(id)
);

CREATE TABLE project_log (
                             id INT NOT NULL AUTO_INCREMENT,
                             project VARCHAR(100),
                             project_description TEXT,
                             progress VARCHAR(100),
                             user_id INT NOT NULL,
                             pattern_url VARCHAR(2048),
                             PRIMARY KEY (id),
                             FOREIGN KEY (user_id) REFERENCES user(id)
);

CREATE TABLE project_yarn (
                              project_id INT NOT NULL,
                              yarn_id INT NOT NULL,
                              PRIMARY KEY (project_id, yarn_id),
                              FOREIGN KEY (project_id)
                                  REFERENCES project_log(id) ON DELETE CASCADE,
                              FOREIGN KEY (yarn_id)
                                  REFERENCES yarn_log(id) ON DELETE CASCADE
);

INSERT INTO user (id, name, email, username)
VALUES
    (1, 'Katie Schmidt', 'katie@example.com', 'katieSchmidt'),
    (5, 'Test User', 'test@example.com', 'testUser');

INSERT INTO yarn_log
(id, brand_name, color, yarn_amount, yarn_size,
 hook_size, bought_from, user_id)
VALUES
    (1, 'Lions Brand', 'purple', 2, '3', '5.5', 'Michaels', 1),
    (2, 'Red Heart', 'White and grey', 1, '2', '4 or 4.5', 'Walmart', 1);

INSERT INTO project_log
(id, project, project_description, progress, user_id, pattern_url)
VALUES
    (1, 'Winter Hat', 'Half double crochet hat', 'In Progress', 1, NULL),
    (2, 'Scarf', 'Crochet scarf with fringe', 'Completed', 1, NULL);

INSERT INTO project_yarn (project_id, yarn_id)
VALUES
    (1, 1),
    (2, 2);