-- clear existing data
truncate table employee_skill, employee, department restart identity cascade;

-- insert department data
insert into department (name, code, metadata)
values ('Engineering', 'ENG', '{"budget": 1000000, "headcount_limit": 50}'),
       ('Human Resources', 'HR', '{"budget": 300000, "headcount_limit": 15}'),
       ('Finance', 'FIN', '{"budget": 500000, "headcount_limit": 20}'),
       ('Marketing', 'MKT', '{"budget": 400000, "headcount_limit": 25}'),
       ('Operations', 'OPS', '{"budget": 600000, "headcount_limit": 30}');

-- insert employee data
insert into employee (first_name, last_name, email, salary, hire_date, department_id, status, tags, profile)
values ('John', 'Doe', 'john.doe@company.com', 95000.00, '2020-01-15', 1, 'ACTIVE',
        ARRAY['java', 'spring', 'postgresql'],
        '{"level": "Senior", "remote": true, "certifications": ["AWS", "K8s"]}'),
       ('Jane', 'Smith', 'jane.smith@company.com', 102000.00, '2019-06-20', 1, 'ACTIVE',
        ARRAY['java', 'kotlin', 'microservices'],
        '{"level": "Lead", "remote": true, "certifications": ["GCP", "CKA"]}'),
       ('Bob', 'Johnson', 'bob.johnson@company.com', 65000.00, '2021-03-10', 2, 'ACTIVE',
        ARRAY['recruiting', 'training'],
        '{"level": "Mid", "remote": false}'),
       ('Alice', 'Williams', 'alice.williams@company.com', 110000.00, '2018-11-05', 3, 'ACTIVE',
        ARRAY['accounting', 'analysis', 'reporting'],
        '{"level": "Senior", "remote": true, "certifications": ["CPA"]}'),
       ('Charlie', 'Brown', 'charlie.brown@company.com', 55000.00, '2022-07-01', 4, 'INACTIVE',
        ARRAY['social-media', 'content'],
        '{"level": "Junior", "remote": false}'),
       ('Diana', 'Miller', 'diana.miller@company.com', 88000.00, '2020-09-15', 1, 'ACTIVE',
        ARRAY['python', 'data-science', 'ml'],
        '{"level": "Mid", "remote": true}'),
       ('Edward', 'Davis', 'edward.davis@company.com', 72000.00, '2021-01-20', 5, 'ON_LEAVE',
        ARRAY['logistics', 'supply-chain'],
        '{"level": "Mid", "remote": false}'),
       ('Fiona', 'Garcia', 'fiona.garcia@company.com', 98000.00, '2019-04-10', 1, 'ACTIVE',
        ARRAY['devops', 'aws', 'terraform'],
        '{"level": "Senior", "remote": true, "certifications": ["AWS-SA", "Terraform"]}');

-- insert employee skill data
insert into employee_skill (employee_id, skill_name, proficiency_level, certified, certified_date)
values (1, 'Java', 5, true, '2022-01-15'),
       (1, 'Spring Boot', 5, true, '2022-03-20'),
       (1, 'PostgreSQL', 4, false, NULL),
       (1, 'Docker', 4, true, '2023-01-10'),
       (2, 'Java', 5, true, '2021-06-15'),
       (2, 'Kotlin', 4, false, NULL),
       (2, 'System Design', 5, false, NULL),
       (3, 'Recruiting', 4, false, NULL),
       (3, 'HR Management', 3, true, '2022-08-01'),
       (4, 'Financial Analysis', 5, true, '2020-03-15'),
       (4, 'Excel', 5, false, NULL),
       (4, 'SAP', 4, true, '2021-11-20'),
       (6, 'Python', 4, true, '2022-05-10'),
       (6, 'Machine Learning', 4, false, NULL),
       (6, 'TensorFlow', 3, false, NULL),
       (8, 'AWS', 5, true, '2021-09-01'),
       (8, 'Terraform', 4, true, '2022-02-15'),
       (8, 'Kubernetes', 4, true, '2022-07-20');