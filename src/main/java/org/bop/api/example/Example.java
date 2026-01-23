package org.bop.api.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.bop.api.base.entities.BaseEntity;
import org.bop.api.example.dto.ExampleRequest;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.SQLRestriction;

@Table(name = "examples")
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
@SQLRestriction("is_delete = false") // 해당 엔티티를 조회하는 모든 쿼리에 자동으로 'AND is_delete = false'를 적용
public class Example extends BaseEntity {

    @Column(nullable = false)
    @Comment(value = "이름")
    private String name;

    @Column(nullable = false)
    @Comment(value = "이메일")
    private String email;

    @Column(nullable = false)
    @Comment(value = "비밀번호")
    private String password;

    @Column(name = "is_delete", nullable = false, columnDefinition = "boolean default false")
    private Boolean isDelete;

    public void save(ExampleRequest request){
        duplicationField(request);
        this.isDelete = false;
    }

    public void update(ExampleRequest request){
        duplicationField(request);
    }

    public void softDelete(){
        this.isDelete = true;
    }

    private void duplicationField(ExampleRequest request){
        this.name = request.name();
        this.email = request.email();
        this.password = request.password();
    }

}
