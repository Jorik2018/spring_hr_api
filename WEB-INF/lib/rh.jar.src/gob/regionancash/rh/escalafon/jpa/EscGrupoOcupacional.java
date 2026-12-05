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
/*     */ @Table(name = "esc_gocupacional")
/*     */ @XmlRootElement
/*     */ public class EscGrupoOcupacional
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_go")
/*     */   private Short idGo;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "grupo")
/*     */   private String grupo;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idGo")
/*     */   private List<EscNivelRemunerativoUns> escNivelRemunerativoUnsList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idGo")
/*     */   private List<EscNivelRemunerativo> escNivelRemunerativoList;
/*     */   
/*     */   public EscGrupoOcupacional() {}
/*     */   
/*     */   public EscGrupoOcupacional(Short idGo) {
/*  37 */     this.idGo = idGo;
/*     */   }
/*     */   
/*     */   public EscGrupoOcupacional(Short idGo, String grupo) {
/*  41 */     this.idGo = idGo;
/*  42 */     this.grupo = grupo;
/*     */   }
/*     */   
/*     */   public Short getIdGo() {
/*  46 */     return this.idGo;
/*     */   }
/*     */   
/*     */   public void setIdGo(Short idGo) {
/*  50 */     this.idGo = idGo;
/*     */   }
/*     */   
/*     */   public String getGrupo() {
/*  54 */     return this.grupo;
/*     */   }
/*     */   
/*     */   public void setGrupo(String grupo) {
/*  58 */     this.grupo = grupo;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscNivelRemunerativoUns> getEscNivelRemunerativoUnsList() {
/*  63 */     return this.escNivelRemunerativoUnsList;
/*     */   }
/*     */   
/*     */   public void setEscNivelRemunerativoUnsList(List<EscNivelRemunerativoUns> escNivelRemunerativoUnsList) {
/*  67 */     this.escNivelRemunerativoUnsList = escNivelRemunerativoUnsList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscNivelRemunerativo> getEscNivelRemunerativoList() {
/*  72 */     return this.escNivelRemunerativoList;
/*     */   }
/*     */   
/*     */   public void setEscNivelRemunerativoList(List<EscNivelRemunerativo> escNivelRemunerativoList) {
/*  76 */     this.escNivelRemunerativoList = escNivelRemunerativoList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  81 */     int hash = 0;
/*  82 */     hash += (this.idGo != null) ? this.idGo.hashCode() : 0;
/*  83 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  89 */     if (!(object instanceof EscGrupoOcupacional)) {
/*  90 */       return false;
/*     */     }
/*  92 */     EscGrupoOcupacional other = (EscGrupoOcupacional)object;
/*  93 */     if ((this.idGo == null && other.idGo != null) || (this.idGo != null && !this.idGo.equals(other.idGo))) {
/*  94 */       return false;
/*     */     }
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 101 */     return "org.jsuns.escalafon.jpa.EscGrupoOcupacional[ idGo=" + this.idGo + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscGrupoOcupacional.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */