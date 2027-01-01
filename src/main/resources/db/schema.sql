CREATE DATABASE IF NOT EXISTS emp_evaluation DEFAULT CHARACTER SET utf8mb4;
USE emp_evaluation;

CREATE TABLE employee (
  id        INT AUTO_INCREMENT PRIMARY KEY,
  name      VARCHAR(20) NOT NULL,
  number    VARCHAR(10) NOT NULL UNIQUE,
  position  VARCHAR(20) NOT NULL
);

CREATE TABLE employee_score (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  employee_id INT NOT NULL,
  type        ENUM('PLUS','MINUS') NOT NULL,
  reason      VARCHAR(100) NOT NULL,
  score       INT NOT NULL,
  month       VARCHAR(7) NOT NULL,
  CONSTRAINT fk_emp FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE CASCADE
);

-- 34 名员工
INSERT INTO employee(name,number,position) VALUES
('姜月洁','A00807','主管'),('许洋','D00504','采购员'),('潘俊','D00985','报关员'),
('王军','B01368','采购员'),('刘伟','A00775','物管员'),('史晓峰','A00222','主管'),
('田国辉','A01095','主管'),('顾继广','A00136','总管'),('凡文','B01604','采购员'),
('舒连生','A00451','主管'),('吕昊','A01053','主管'),('熊鑫','A01074','采购员'),
('孙乐平','A00253','高级主管'),('赵蓓','B00743','采购员'),('范越','A01073','采购员'),
('薛迎春','A00258','采购员'),('石玲','A00313','高级主管'),('张冬阳','A00923','主管'),
('闫正昌','A01043','主管'),('胡洪华','A00167','高级主管'),('李维欢','A00958','主管'),
('田露','B01043','采购员'),('王勇','A00962','主管'),('刘焕飞','A00450','高级主管'),
('万翠萍','A00171','主管'),('沈斌','A01370','报关员'),('朱蓉','D00298','资料员'),
('周荣辉','A00166','高级主管'),('邢文伟','A00216','主管'),('徐琳','A01042','采购员'),
('江玥','A00991','主管'),('郑燕','A00126','采购员'),('宋余峰','A00113','高级主管'),
('曹会如','A00169','资料员');

-- 示例：给 id=1 的员工加 2 条分（2025年7月）
INSERT INTO employee_score(employee_id,type,reason,score,month) VALUES
(1,'PLUS','项目提前完成',20,'2025-07'),
(1,'MINUS','迟到',5,'2025-07');

-- 添加索引提升查询性能
CREATE INDEX idx_emp_score_month ON employee_score(month);