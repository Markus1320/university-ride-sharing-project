package gruppeO.backend.Chat;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

   @Query("SELECT m FROM Message m where m.chatRoom.id =:chatroomId AND m.isRead=false")
    List<Message>findByUnread(@Param("chatroomId") long chatroomId);

}


