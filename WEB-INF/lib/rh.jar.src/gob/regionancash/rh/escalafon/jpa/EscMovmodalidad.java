/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_movmodalidad")
/*     */ @XmlRootElement
/*     */ public class EscMovmodalidad
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_movmod")
/*     */   private Short idMovmod;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "modalidad")
/*     */   private String modalidad;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "abrev")
/*     */   private String abrev;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idMovmod")
/*     */   private List<EscCarreraLaboral> escCarreraLaboralList;
/*     */   
/*     */   public EscMovmodalidad() {}
/*     */   
/*     */   public EscMovmodalidad(Short idMovmod) {
/*  38 */     this.idMovmod = idMovmod;
/*     */   }
/*     */   
/*     */   public EscMovmodalidad(Short idMovmod, String modalidad, String abrev) {
/*  42 */     this.idMovmod = idMovmod;
/*  43 */     this.modalidad = modalidad;
/*  44 */     this.abrev = abrev;
/*     */   }
/*     */   
/*     */   public Short getIdMovmod() {
/*  48 */     return this.idMovmod;
/*     */   }
/*     */   
/*     */   public void setIdMovmod(Short idMovmod) {
/*  52 */     this.idMovmod = idMovmod;
/*     */   }
/*     */   
/*     */   public String getModalidad() {
/*  56 */     return this.modalidad;
/*     */   }
/*     */   
/*     */   public void setModalidad(String modalidad) {
/*  60 */     this.modalidad = modalidad;
/*     */   }
/*     */   
/*     */   public String getAbrev() {
/*  64 */     return this.abrev;
/*     */   }
/*     */   
/*     */   public void setAbrev(String abrev) {
/*  68 */     this.abrev = abrev;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCarreraLaboral> getEscCarreraLaboralList() {
/*  73 */     return this.escCarreraLaboralList;
/*     */   }
/*     */   
/*     */   public void setEscCarreraLaboralList(List<EscCarreraLaboral> escCarreraLaboralList) {
/*  77 */     this.escCarreraLaboralList = escCarreraLaboralList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  82 */     int hash = 0;
/*  83 */     hash += (this.idMovmod != null) ? this.idMovmod.hashCode() : 0;
/*  84 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  90 */     if (!(object instanceof EscMovmodalidad)) {
/*  91 */       return false;
/*     */     }
/*  93 */     EscMovmodalidad other = (EscMovmodalidad)object;
/*  94 */     if ((this.idMovmod == null && other.idMovmod != null) || (this.idMovmod != null && !this.idMovmod.equals(other.idMovmod))) {
/*  95 */       return false;
/*     */     }
/*  97 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 102 */     return "org.jsuns.escalafon.jpa.EscMovmodalidad[ idMovmod=" + this.idMovmod + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscMovmodalidad.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */