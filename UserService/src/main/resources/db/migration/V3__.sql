ALTER TABLE device
DROP
FOREIGN KEY fk_device_user;

DROP TABLE device;

ALTER TABLE users
    MODIFY address VARCHAR (255);

ALTER TABLE users
    MODIFY name VARCHAR (255);

ALTER TABLE users
    MODIFY name VARCHAR (255) NULL;

ALTER TABLE users
    MODIFY surname VARCHAR (255);