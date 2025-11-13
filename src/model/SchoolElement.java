package model;

import visitor.SchoolVisitor;


public interface SchoolElement {
    void accept(SchoolVisitor visitor);
}
