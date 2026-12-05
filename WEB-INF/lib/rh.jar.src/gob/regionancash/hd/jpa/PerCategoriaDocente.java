/*    */ package gob.regionancash.hd.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.GeneratedValue;
/*    */ import javax.persistence.GenerationType;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ import javax.validation.constraints.NotNull;
/*    */ import javax.validation.constraints.Size;
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "per_categoria_docente")
/*    */ public class PerCategoriaDocente
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_categoria")
/*    */   private Integer idCategoria;
/*    */   @Basic(optional = false)
/*    */   @NotNull
/*    */   @Size(min = 1, max = 30)
/*    */   @Column(name = "categoria")
/*    */   private String name;
/*    */   
/*    */   public PerCategoriaDocente() {}
/*    */   
/*    */   public PerCategoriaDocente(Integer idCategoria) {
/* 35 */     this.idCategoria = idCategoria;
/*    */   }
/*    */   
/*    */   public PerCategoriaDocente(Integer idCategoria, String categoria) {
/* 39 */     this.idCategoria = idCategoria;
/* 40 */     this.name = categoria;
/*    */   }
/*    */   
/*    */   public Integer getIdCategoria() {
/* 44 */     return this.idCategoria;
/*    */   }
/*    */   
/*    */   public void setIdCategoria(Integer idCategoria) {
/* 48 */     this.idCategoria = idCategoria;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 52 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 56 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 61 */     int hash = 0;
/* 62 */     hash += (this.idCategoria != null) ? this.idCategoria.hashCode() : 0;
/* 63 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 69 */     if (!(object instanceof PerCategoriaDocente)) {
/* 70 */       return false;
/*    */     }
/* 72 */     PerCategoriaDocente other = (PerCategoriaDocente)object;
/* 73 */     if ((this.idCategoria == null && other.idCategoria != null) || (this.idCategoria != null && !this.idCategoria.equals(other.idCategoria))) {
/* 74 */       return false;
/*    */     }
/* 76 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 81 */     return "gob.regionancash.hd.jpa.PerCategoriaDocente[ idCategoria=" + this.idCategoria + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/hd/jpa/PerCategoriaDocente.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */