/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_nivel_estudios")
/*     */ @XmlRootElement
/*     */ public class EscNivelEstudio
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_nivel")
/*     */   private Short idNivel;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "nivel")
/*     */   private String nombre;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "abrev")
/*     */   private String abrev;
/*     */   @Column(name = "ambito")
/*     */   private String ambito;
/*     */   @Column(name = "ultimo")
/*     */   private Boolean ultimo;
/*     */   
/*     */   public EscNivelEstudio() {}
/*     */   
/*     */   public EscNivelEstudio(Short idNivel) {
/*  38 */     this.idNivel = idNivel;
/*     */   }
/*     */   
/*     */   public Short getIdNivel() {
/*  42 */     return this.idNivel;
/*     */   }
/*     */   
/*     */   public void setIdNivel(Short idNivel) {
/*  46 */     this.idNivel = idNivel;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  50 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nivel) {
/*  54 */     this.nombre = nivel;
/*     */   }
/*     */   
/*     */   public String getAbrev() {
/*  58 */     return this.abrev;
/*     */   }
/*     */   
/*     */   public void setAbrev(String abrev) {
/*  62 */     this.abrev = abrev;
/*     */   }
/*     */   
/*     */   public String getAmbito() {
/*  66 */     return this.ambito;
/*     */   }
/*     */   
/*     */   public void setAmbito(String ambito) {
/*  70 */     this.ambito = ambito;
/*     */   }
/*     */   
/*     */   public Boolean getUltimo() {
/*  74 */     return this.ultimo;
/*     */   }
/*     */   
/*     */   public void setUltimo(Boolean ultimo) {
/*  78 */     this.ultimo = ultimo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  92 */     int hash = 0;
/*  93 */     hash += (this.idNivel != null) ? this.idNivel.hashCode() : 0;
/*  94 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 100 */     if (!(object instanceof EscNivelEstudio)) {
/* 101 */       return false;
/*     */     }
/* 103 */     EscNivelEstudio other = (EscNivelEstudio)object;
/* 104 */     if ((this.idNivel == null && other.idNivel != null) || (this.idNivel != null && !this.idNivel.equals(other.idNivel))) {
/* 105 */       return false;
/*     */     }
/* 107 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 112 */     return "org.jsuns.escalafon.jpa.EscNivelEstudios[ idNivel=" + this.idNivel + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscNivelEstudio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */