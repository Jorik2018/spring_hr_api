/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.List;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.OneToMany;
/*    */ import javax.persistence.Table;
/*    */ import javax.xml.bind.annotation.XmlTransient;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "esc_categoria_doc")
/*    */ public class EscCategoriaDoc
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_cat")
/*    */   private Integer idCat;
/*    */   @Column(name = "nombre")
/*    */   private String nombre;
/*    */   @OneToMany(mappedBy = "idCat")
/*    */   private List<EscNivelRemunerativoUns> escNivelRemunerativoUnsList;
/*    */   @OneToMany(mappedBy = "idCat")
/*    */   private List<EscCategoria> escCategoriaList;
/*    */   
/*    */   public EscCategoriaDoc() {}
/*    */   
/*    */   public EscCategoriaDoc(Integer idCat) {
/* 33 */     this.idCat = idCat;
/*    */   }
/*    */   
/*    */   public Integer getIdCat() {
/* 37 */     return this.idCat;
/*    */   }
/*    */   
/*    */   public void setIdCat(Integer idCat) {
/* 41 */     this.idCat = idCat;
/*    */   }
/*    */   
/*    */   public String getNombre() {
/* 45 */     return this.nombre;
/*    */   }
/*    */   
/*    */   public void setNombre(String nombre) {
/* 49 */     this.nombre = nombre;
/*    */   }
/*    */   
/*    */   @XmlTransient
/*    */   public List<EscNivelRemunerativoUns> getEscNivelRemunerativoUnsList() {
/* 54 */     return this.escNivelRemunerativoUnsList;
/*    */   }
/*    */   
/*    */   public void setEscNivelRemunerativoUnsList(List<EscNivelRemunerativoUns> escNivelRemunerativoUnsList) {
/* 58 */     this.escNivelRemunerativoUnsList = escNivelRemunerativoUnsList;
/*    */   }
/*    */   
/*    */   @XmlTransient
/*    */   public List<EscCategoria> getEscCategoriaList() {
/* 63 */     return this.escCategoriaList;
/*    */   }
/*    */   
/*    */   public void setEscCategoriaList(List<EscCategoria> escCategoriaList) {
/* 67 */     this.escCategoriaList = escCategoriaList;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 72 */     int hash = 0;
/* 73 */     hash += (this.idCat != null) ? this.idCat.hashCode() : 0;
/* 74 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 80 */     if (!(object instanceof EscCategoriaDoc)) {
/* 81 */       return false;
/*    */     }
/* 83 */     EscCategoriaDoc other = (EscCategoriaDoc)object;
/* 84 */     if ((this.idCat == null && other.idCat != null) || (this.idCat != null && !this.idCat.equals(other.idCat))) {
/* 85 */       return false;
/*    */     }
/* 87 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 92 */     return "org.jsuns.escalafon.jpa.EscCategoriaDoc[ idCat=" + this.idCat + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCategoriaDoc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */