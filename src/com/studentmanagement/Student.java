package com.studentmanagement;

public class Student
{
        // Instance Variable

        private int studentId;
        private String name;
        private int age;
        private String course;

        // Constructor

        public Student(int studentId , String name , int age, String course)
        {
            this.studentId = studentId;
            this.name = name;
            this.age = age;
            this.course = course;
        }

        // Getter and Setter
        public int getStudentId()
        {
            return studentId;
        }

        public void setStudentId(int studentId)
        {
            this.studentId = studentId;
        }

        public String getName()
        {
            return name;
        }

        public void setName(String name)
        {
            this.name = name;
        }

        public int getAge()
        {
            return age;
        }

        public void setAge(int age)
        {
            this.age = age;
        }

        public String getCourse()
        {
            return course;
        }

        public void setCourse(String course)
        {
            this.course = course;
        }


        // toString() method
        @Override
        public String toString()
        {
            return "Strudent{" +
                    "studentId=" + studentId +
                    ", name='" + name + '\'' +
                    ", age=" + age +
                    ", course='" + course + '\'' +
            '}';
        }

    }

