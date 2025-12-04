CREATE TABLE criminal_dataset_fixed (
    id INT AUTO_INCREMENT PRIMARY KEY,
    person_id INT,
    name VARCHAR(255),
    gender VARCHAR(20),
    label VARCHAR(50),
    crime_details VARCHAR(255),
    image_path VARCHAR(500)
);
 
 SELECT * FROM criminal_dataset_fixed;