CREATE TABLE IF NOT EXISTS GAME (
                                    GAME_ID        BIGINT        NOT NULL AUTO_INCREMENT,
                                    GAME_NAME      VARCHAR(150)  NOT NULL,
    DURATION_HOURS INT           NOT NULL,
    PRICE          DECIMAL(10,2) NOT NULL,
    RELEASE_DATE   DATE          NOT NULL,
    MULTIPLAYER    BOOLEAN       NOT NULL DEFAULT FALSE,
    PRIMARY KEY (GAME_ID)
    );

INSERT INTO GAME (GAME_NAME, DURATION_HOURS, PRICE, RELEASE_DATE, MULTIPLAYER) VALUES
                                                                                   ('Hollow Knight',                     40,  59.90, '2027-07-15', FALSE),
                                                                                   ('Celeste',                           12,  49.90, '2027-08-01', FALSE),
                                                                                   ('Hades II',                          50,  89.90, '2027-09-10', FALSE),
                                                                                   ('Stardew Valley',                   100,  29.90, '2027-07-20', FALSE),
                                                                                   ('Cuphead',                           10,  79.90, '2027-10-01', TRUE),
                                                                                   ('Ori and the Will of the Wisps',     12,  89.90, '2027-11-15', FALSE),
                                                                                   ('Dead Cells',                        30,  69.90, '2027-07-30', TRUE),
                                                                                   ('Shovel Knight',                     15,  49.90, '2027-08-20', TRUE),
                                                                                   ('Undertale',                         10,  19.90, '2027-09-05', FALSE),
                                                                                   ('Disco Elysium',                     60,  99.90, '2027-12-01', FALSE);

select * from GAME;